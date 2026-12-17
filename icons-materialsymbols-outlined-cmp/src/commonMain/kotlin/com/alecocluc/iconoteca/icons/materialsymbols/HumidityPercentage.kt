package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HumidityPercentage: ImageVector
    get() {
        if (_HumidityPercentage != null) {
            return _HumidityPercentage!!
        }
        _HumidityPercentage = ImageVector.Builder(
            name = "HumidityPercentage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(615.5f, 695.38f)
                quadTo(630f, 680.76f, 630f, 659.88f)
                quadTo(630f, 639f, 615.38f, 624.5f)
                quadTo(600.76f, 610f, 579.88f, 610f)
                quadTo(559f, 610f, 544.5f, 624.62f)
                quadTo(530f, 639.24f, 530f, 660.12f)
                quadTo(530f, 681f, 544.62f, 695.5f)
                quadTo(559.24f, 710f, 580.12f, 710f)
                quadTo(601f, 710f, 615.5f, 695.38f)
                close()
                moveTo(378f, 704f)
                lineTo(624f, 458f)
                lineTo(582f, 416f)
                lineTo(336f, 662f)
                lineTo(378f, 704f)
                close()
                moveTo(415.5f, 495.38f)
                quadTo(430f, 480.76f, 430f, 459.88f)
                quadTo(430f, 439f, 415.38f, 424.5f)
                quadTo(400.76f, 410f, 379.88f, 410f)
                quadTo(359f, 410f, 344.5f, 424.62f)
                quadTo(330f, 439.24f, 330f, 460.12f)
                quadTo(330f, 481f, 344.62f, 495.5f)
                quadTo(359.24f, 510f, 380.12f, 510f)
                quadTo(401f, 510f, 415.5f, 495.38f)
                close()
                moveTo(251.5f, 786f)
                quadTo(160f, 692f, 160f, 552f)
                quadTo(160f, 452f, 239.5f, 334.5f)
                quadTo(319f, 217f, 480f, 80f)
                quadTo(641f, 217f, 720.5f, 334.5f)
                quadTo(800f, 452f, 800f, 552f)
                quadTo(800f, 692f, 708.5f, 786f)
                quadTo(617f, 880f, 480f, 880f)
                quadTo(343f, 880f, 251.5f, 786f)
                close()
                moveTo(666f, 743.5f)
                quadTo(740f, 667f, 740f, 551.68f)
                quadTo(740f, 473f, 673.5f, 372.5f)
                quadTo(607f, 272f, 480f, 160f)
                quadTo(353f, 272f, 286.5f, 372.5f)
                quadTo(220f, 473f, 220f, 551.68f)
                quadTo(220f, 667f, 294f, 743.5f)
                quadTo(368f, 820f, 480f, 820f)
                quadTo(592f, 820f, 666f, 743.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HumidityPercentage!!
    }

@Suppress("ObjectPropertyName")
private var _HumidityPercentage: ImageVector? = null
