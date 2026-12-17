package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAlert32: ImageVector
    get() {
        if (_PersonAlert32 != null) {
            return _PersonAlert32!!
        }
        _PersonAlert32 = ImageVector.Builder(
            name = "PersonAlert32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 9f)
                arcTo(7f, 7f, 0f, true, true, 8f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(6.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 15f, 30f)
                curveToRelative(1.7f, 0f, 3.31f, -0.23f, 4.78f, -0.65f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, -0.02f, -0.25f)
                lineToRelative(-0.01f, -0.1f)
                horizontalLineTo(16.6f)
                arcToRelative(2.21f, 2.21f, 0f, false, true, -1.72f, -1f)
                arcToRelative(13.64f, 13.64f, 0f, false, true, -7.12f, -1.9f)
                curveTo(5.94f, 24.96f, 5f, 23.48f, 5f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(10.58f)
                curveToRelative(0.1f, -0.71f, 0.33f, -1.38f, 0.65f, -2f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(17f, -2f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(2.66f)
                lineToRelative(-2.3f, 2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, 1.24f)
                horizontalLineToRelative(13.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, -1.25f)
                lineToRelative(-2.3f, -2.6f)
                verticalLineTo(21f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.24f, -2f)
                horizontalLineToRelative(4.49f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.25f, 2f)
                close()
            }
        }.build()
        return _PersonAlert32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert32: ImageVector? = null
