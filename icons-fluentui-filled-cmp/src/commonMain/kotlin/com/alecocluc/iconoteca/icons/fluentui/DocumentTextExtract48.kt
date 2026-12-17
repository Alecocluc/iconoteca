package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTextExtract48: ImageVector
    get() {
        if (_DocumentTextExtract48 != null) {
            return _DocumentTextExtract48!!
        }
        _DocumentTextExtract48 = ImageVector.Builder(
            name = "DocumentTextExtract48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 15.75f)
                curveTo(24f, 18.1f, 25.9f, 20f, 28.25f, 20f)
                horizontalLineTo(40f)
                verticalLineToRelative(19.75f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(33.5f)
                horizontalLineToRelative(12.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                horizontalLineTo(8f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineTo(24f)
                verticalLineToRelative(11.75f)
                close()
                moveTo(16.25f, 35.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
                moveToRelative(4.5f, -6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-4.5f, -6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(15.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(26.5f, 4.37f)
                curveToRelative(0.47f, 0.21f, 0.9f, 0.5f, 1.26f, 0.88f)
                lineToRelative(11f, 10.99f)
                curveToRelative(0.36f, 0.37f, 0.66f, 0.8f, 0.87f, 1.26f)
                horizontalLineTo(28.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(4.37f)
                close()
            }
        }.build()
        return _DocumentTextExtract48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTextExtract48: ImageVector? = null
