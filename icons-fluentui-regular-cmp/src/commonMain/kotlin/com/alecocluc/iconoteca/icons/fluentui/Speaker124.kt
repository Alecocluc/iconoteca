package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker124: ImageVector
    get() {
        if (_Speaker124 != null) {
            return _Speaker124!!
        }
        _Speaker124 = ImageVector.Builder(
            name = "Speaker124",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 3.44f)
                curveToRelative(0.2f, 0.23f, 0.3f, 0.51f, 0.3f, 0.81f)
                verticalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.06f, 0.96f)
                lineTo(7.98f, 16.5f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-4.5f)
                curveTo(2f, 8.51f, 3f, 7.5f, 4.25f, 7.5f)
                horizontalLineToRelative(3.73f)
                lineToRelative(4.96f, -4.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0.14f)
                close()
                moveTo(13.5f, 4.8f)
                lineTo(8.52f, 9f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.27f)
                lineToRelative(4.98f, 4.21f)
                verticalLineTo(4.8f)
                close()
                moveToRelative(3.6f, 3.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0.25f)
                curveToRelative(0.58f, 0.94f, 0.87f, 2f, 0.87f, 3.14f)
                curveToRelative(0f, 1.15f, -0.3f, 2.2f, -0.87f, 3.14f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.28f, -0.78f)
                curveToRelative(0.43f, -0.7f, 0.65f, -1.48f, 0.65f, -2.36f)
                curveToRelative(0f, -0.88f, -0.22f, -1.66f, -0.65f, -2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.25f, -1.03f)
                close()
            }
        }.build()
        return _Speaker124!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker124: ImageVector? = null
