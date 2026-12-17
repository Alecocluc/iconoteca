package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CrownSubtract24: ImageVector
    get() {
        if (_CrownSubtract24 != null) {
            return _CrownSubtract24!!
        }
        _CrownSubtract24 = ImageVector.Builder(
            name = "CrownSubtract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.46f, 6.37f)
                arcTo(2f, 2f, 0f, false, false, 12f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -1.46f, 3.37f)
                lineTo(7.92f, 9.65f)
                curveToRelative(-0.07f, 0.1f, -0.2f, 0.12f, -0.3f, 0.07f)
                lineTo(4.95f, 8.39f)
                arcTo(2.01f, 2.01f, 0f, false, false, 3f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -0.44f, 3.95f)
                lineToRelative(1.8f, 9.62f)
                curveToRelative(0.16f, 0.83f, 0.88f, 1.43f, 1.72f, 1.43f)
                horizontalLineToRelative(5.94f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 9.03f, -8.95f)
                lineToRelative(0.4f, -2.1f)
                arcToRelative(2f, 2f, 0f, true, false, -2.41f, -1.56f)
                lineToRelative(-2.65f, 1.33f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.3f, -0.07f)
                lineToRelative(-2.63f, -3.28f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9f, 0f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _CrownSubtract24!!
    }

@Suppress("ObjectPropertyName")
private var _CrownSubtract24: ImageVector? = null
