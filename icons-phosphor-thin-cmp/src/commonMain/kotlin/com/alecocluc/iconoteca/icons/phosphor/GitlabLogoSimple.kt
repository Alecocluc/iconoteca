package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GitlabLogoSimple: ImageVector
    get() {
        if (_GitlabLogoSimple != null) {
            return _GitlabLogoSimple!!
        }
        _GitlabLogoSimple = ImageVector.Builder(
            name = "GitlabLogoSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226.27f, 118.11f)
                lineTo(206.38f, 42f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, -15.16f, -0.75f)
                lineTo(172.57f, 92f)
                horizontalLineTo(83.43f)
                lineTo(64.78f, 41.24f)
                arcTo(7.94f, 7.94f, 0f, false, false, 49.62f, 42f)
                lineTo(29.73f, 118.11f)
                arcToRelative(53.16f, 53.16f, 0f, false, false, 20.44f, 56.68f)
                lineToRelative(73.27f, 51.76f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, 9.12f, 0f)
                lineToRelative(73.27f, -51.76f)
                arcTo(53.16f, 53.16f, 0f, false, false, 226.27f, 118.11f)
                close()
                moveToRelative(-25.05f, 50.14f)
                lineTo(128f, 220f)
                lineTo(54.78f, 168.25f)
                arcToRelative(45.11f, 45.11f, 0f, false, true, -17.31f, -48.11f)
                lineToRelative(19.84f, -76f)
                lineTo(76.89f, 97.38f)
                arcTo(4f, 4f, 0f, false, false, 80.64f, 100f)
                horizontalLineToRelative(94.72f)
                arcToRelative(4f, 4f, 0f, false, false, 3.75f, -2.62f)
                lineToRelative(19.57f, -53.22f)
                lineToRelative(19.85f, 76f)
                arcTo(45.11f, 45.11f, 0f, false, true, 201.22f, 168.25f)
                close()
            }
        }.build()
        return _GitlabLogoSimple!!
    }

@Suppress("ObjectPropertyName")
private var _GitlabLogoSimple: ImageVector? = null
