package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextEditStyle24: ImageVector
    get() {
        if (_TextEditStyle24 != null) {
            return _TextEditStyle24!!
        }
        _TextEditStyle24 = ImageVector.Builder(
            name = "TextEditStyle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.06f, 8.45f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 0f, 4.55f)
                lineToRelative(-7.12f, 7.1f)
                curveToRelative(-0.26f, 0.27f, -0.59f, 0.46f, -0.94f, 0.57f)
                lineToRelative(-4.3f, 1.29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.24f, -1.27f)
                lineToRelative(1.36f, -4.22f)
                curveToRelative(0.11f, -0.34f, 0.3f, -0.65f, 0.56f, -0.9f)
                lineToRelative(7.13f, -7.13f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 4.55f, 0f)
                close()
                moveToRelative(-3.5f, 1.05f)
                lineToRelative(-7.12f, 7.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.19f, 0.3f)
                lineToRelative(-1.07f, 3.32f)
                lineToRelative(3.38f, -1.02f)
                curveToRelative(0.12f, -0.03f, 0.23f, -0.1f, 0.32f, -0.18f)
                lineTo(19f, 11.94f)
                arcToRelative(1.72f, 1.72f, 0f, true, false, -2.43f, -2.44f)
                close()
                moveToRelative(-8.4f, -7.13f)
                lineToRelative(0.04f, 0.1f)
                lineToRelative(3.25f, 8.25f)
                lineToRelative(-1.15f, 1.16f)
                lineTo(9.56f, 10f)
                horizontalLineTo(5.44f)
                lineToRelative(-1f, 2.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.87f, 0.45f)
                lineToRelative(-0.1f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.45f, -0.87f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(3.76f, -9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.1f)
                close()
                moveTo(7.5f, 4.79f)
                lineTo(6.04f, 8.5f)
                horizontalLineToRelative(2.92f)
                lineTo(7.5f, 4.8f)
                close()
            }
        }.build()
        return _TextEditStyle24!!
    }

@Suppress("ObjectPropertyName")
private var _TextEditStyle24: ImageVector? = null
