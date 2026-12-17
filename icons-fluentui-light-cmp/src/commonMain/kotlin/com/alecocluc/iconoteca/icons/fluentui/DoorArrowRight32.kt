package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DoorArrowRight32: ImageVector
    get() {
        if (_DoorArrowRight32 != null) {
            return _DoorArrowRight32!!
        }
        _DoorArrowRight32 = ImageVector.Builder(
            name = "DoorArrowRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(5f, 28.55f, 6.46f, 30f, 8.25f, 30f)
                horizontalLineToRelative(9.02f)
                arcToRelative(9.06f, 9.06f, 0f, false, true, -0.9f, -1f)
                horizontalLineTo(8.26f)
                curveTo(7.01f, 29f, 6f, 28f, 6f, 26.75f)
                verticalLineTo(5.25f)
                curveTo(6f, 4.01f, 7f, 3f, 8.25f, 3f)
                horizontalLineToRelative(15.5f)
                curveTo(24.99f, 3f, 26f, 4f, 26f, 5.25f)
                verticalLineToRelative(9.6f)
                curveToRelative(0.34f, 0.1f, 0.68f, 0.22f, 1f, 0.36f)
                verticalLineTo(5.25f)
                curveTo(27f, 3.45f, 25.54f, 2f, 23.75f, 2f)
                horizontalLineTo(8.25f)
                close()
                moveTo(23.5f, 16f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveTo(18f, 23.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4f, -4f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.72f, 2.72f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(-8.5f, -6f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 3.5f)
                close()
            }
        }.build()
        return _DoorArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _DoorArrowRight32: ImageVector? = null
