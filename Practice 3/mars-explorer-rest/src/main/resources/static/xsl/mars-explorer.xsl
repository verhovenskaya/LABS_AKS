<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8" indent="yes"/>

    <!-- Главная точка преобразования -->
    <xsl:template match="/">
        <html lang="ru">
            <head>
                <meta charset="UTF-8"/>
                <title>Mars Explorer REST API</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        background: #f3f5f8;
                        color: #263238;
                        margin: 0;
                        padding: 30px;
                    }
                    header {
                        background: #263b50;
                        color: white;
                        padding: 25px;
                        border-radius: 10px;
                    }
                    nav {
                        margin: 20px 0;
                    }
                    nav a, .link {
                        display: inline-block;
                        margin: 5px;
                        padding: 10px 15px;
                        background: #dce8f2;
                        color: #17476b;
                        text-decoration: none;
                        border-radius: 5px;
                    }
                    nav a:hover, .link:hover {
                        background: #bfd6e8;
                    }
                    table {
                        width: 100%;
                        border-collapse: collapse;
                        background: white;
                        margin-top: 20px;
                    }
                    th, td {
                        padding: 12px;
                        border: 1px solid #ddd;
                        text-align: left;
                    }
                    th {
                        background: #dce8f2;
                    }
                    tr:nth-child(even) {
                        background: #f8fafc;
                    }
                    .card {
                        background: white;
                        padding: 20px;
                        margin: 15px 0;
                        border-radius: 8px;
                    }
                    .label {
                        font-weight: bold;
                    }
                </style>
            </head>
            <body>
                <header>
                    <h1>Mars Explorer</h1>
                    <p>REST API — данные исследования Марса</p>
                </header>

                <nav>
                    <a href="/api/rovers">Марсоходы</a>
                    <a href="/api/missions">Миссии</a>
                    <a href="/api/researches">Исследования</a>
                </nav>

                <xsl:choose>
                    <xsl:when test="List">
                        <xsl:call-template name="list"/>
                    </xsl:when>
                    <xsl:otherwise>
                        <xsl:apply-templates select="*"/>
                    </xsl:otherwise>
                </xsl:choose>
            </body>
        </html>
    </xsl:template>

    <!-- Список объектов -->
    <xsl:template name="list">
        <h2>Список объектов</h2>
        <xsl:choose>
            <xsl:when test="List/item/rover">
                <h3>Миссии</h3>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Название</th>
                        <th>Цель</th>
                        <th>Начало</th>
                        <th>Окончание</th>
                        <th>Марсоход</th>
                    </tr>
                    <xsl:for-each select="List/item">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="name"/></td>
                            <td><xsl:value-of select="objective"/></td>
                            <td><xsl:value-of select="startDate"/></td>
                            <td><xsl:value-of select="endDate"/></td>
                            <td>
                                <a href="/api/rovers/{rover/id}">
                                    <xsl:value-of select="rover/name"/>
                                </a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>
            </xsl:when>

            <xsl:when test="List/item/mission">
                <h3>Исследования</h3>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Название</th>
                        <th>Описание</th>
                        <th>Дата</th>
                        <th>Миссия</th>
                    </tr>
                    <xsl:for-each select="List/item">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td><xsl:value-of select="title"/></td>
                            <td><xsl:value-of select="description"/></td>
                            <td><xsl:value-of select="researchDate"/></td>
                            <td>
                                <a href="/api/missions/{mission/id}">
                                    <xsl:value-of select="mission/name"/>
                                </a>
                            </td>
                        </tr>
                    </xsl:for-each>
                </table>
            </xsl:when>

            <xsl:otherwise>
                <h3>Марсоходы</h3>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Название</th>
                        <th>Год запуска</th>
                        <th>Статус</th>
                        <th>Дата посадки</th>
                    </tr>
                    <xsl:for-each select="List/item">
                        <tr>
                            <td><xsl:value-of select="id"/></td>
                            <td>
                                <a href="/api/rovers/{id}">
                                    <xsl:value-of select="name"/>
                                </a>
                            </td>
                            <td><xsl:value-of select="launchYear"/></td>
                            <td><xsl:value-of select="status"/></td>
                            <td><xsl:value-of select="landingDate"/></td>
                        </tr>
                    </xsl:for-each>
                </table>
            </xsl:otherwise>
        </xsl:choose>
    </xsl:template>

    <!-- Отдельный марсоход -->
    <xsl:template match="Rover">
        <div class="card">
            <h2>Марсоход: <xsl:value-of select="name"/></h2>
            <p><span class="label">ID:</span> <xsl:value-of select="id"/></p>
            <p><span class="label">Год запуска:</span> <xsl:value-of select="launchYear"/></p>
            <p><span class="label">Статус:</span> <xsl:value-of select="status"/></p>
            <p><span class="label">Дата посадки:</span> <xsl:value-of select="landingDate"/></p>
            <a class="link" href="/api/missions">Все миссии</a>
        </div>
    </xsl:template>

    <!-- Отдельная миссия -->
    <xsl:template match="Mission">
        <div class="card">
            <h2>Миссия: <xsl:value-of select="name"/></h2>
            <p><span class="label">ID:</span> <xsl:value-of select="id"/></p>
            <p><span class="label">Цель:</span> <xsl:value-of select="objective"/></p>
            <p><span class="label">Начало:</span> <xsl:value-of select="startDate"/></p>
            <p><span class="label">Окончание:</span> <xsl:value-of select="endDate"/></p>
            <p>
                <span class="label">Марсоход:</span>
                <a href="/api/rovers/{rover/id}">
                    <xsl:value-of select="rover/name"/>
                </a>
            </p>
            <a class="link" href="/api/researches">Все исследования</a>
        </div>
    </xsl:template>

    <!-- Отдельное исследование -->
    <xsl:template match="Research">
        <div class="card">
            <h2>Исследование: <xsl:value-of select="title"/></h2>
            <p><span class="label">ID:</span> <xsl:value-of select="id"/></p>
            <p><span class="label">Описание:</span> <xsl:value-of select="description"/></p>
            <p><span class="label">Дата:</span> <xsl:value-of select="researchDate"/></p>
            <p>
                <span class="label">Миссия:</span>
                <a href="/api/missions/{mission/id}">
                    <xsl:value-of select="mission/name"/>
                </a>
            </p>
            <a class="link" href="/api/rovers/{mission/rover/id}">
                Марсоход: <xsl:value-of select="mission/rover/name"/>
            </a>
        </div>
    </xsl:template>

</xsl:stylesheet>
