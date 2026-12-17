package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker228: ImageVector
    get() {
        if (_Speaker228 != null) {
            return _Speaker228!!
        }
        _Speaker228 = ImageVector.Builder(
            name = "Speaker228",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.4f, 3.9f)
                curveToRelative(0.8f, -0.75f, 2.1f, -0.18f, 2.1f, 0.91f)
                verticalLineToRelative(18.37f)
                curveToRelative(0f, 1.1f, -1.3f, 1.66f, -2.1f, 0.92f)
                lineToRelative(-4.94f, -4.63f)
                curveToRelative(-0.33f, -0.3f, -0.75f, -0.47f, -1.2f, -0.47f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -1.79f, 1.46f, -3.24f, 3.25f, -3.24f)
                horizontalLineToRelative(3.01f)
                curveToRelative(0.45f, 0f, 0.87f, -0.17f, 1.2f, -0.48f)
                lineToRelative(4.93f, -4.63f)
                close()
                moveToRelative(7.24f, 1.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.07f)
                arcToRelative(13.2f, 13.2f, 0f, false, true, 0f, 17.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, -1f)
                arcToRelative(11.7f, 11.7f, 0f, false, false, 0f, -15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.06f, -1.07f)
                close()
                moveTo(20.35f, 8.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.2f, 0.9f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 0f, 9.6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.2f, 0.9f)
                arcToRelative(9.46f, 9.46f, 0f, false, false, 0f, -11.4f)
                close()
            }
        }.build()
        return _Speaker228!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker228: ImageVector? = null
