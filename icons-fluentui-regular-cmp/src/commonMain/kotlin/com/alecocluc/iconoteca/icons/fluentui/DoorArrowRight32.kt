package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoorArrowRight32: ImageVector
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
                moveTo(23.5f, 16f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(0.25f, -14f)
                curveTo(25.55f, 2f, 27f, 3.46f, 27f, 5.25f)
                verticalLineToRelative(9.96f)
                arcToRelative(8.93f, 8.93f, 0f, false, false, -2f, -0.58f)
                verticalLineTo(5.25f)
                curveTo(25f, 4.56f, 24.44f, 4f, 23.75f, 4f)
                horizontalLineTo(8.25f)
                curveTo(7.56f, 4f, 7f, 4.56f, 7f, 5.25f)
                verticalLineToRelative(21.63f)
                curveToRelative(0.07f, 0.63f, 0.6f, 1.12f, 1.25f, 1.12f)
                horizontalLineToRelative(7.46f)
                curveToRelative(0.43f, 0.74f, 0.95f, 1.41f, 1.57f, 2f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 5f, 26.92f)
                verticalLineTo(5.25f)
                curveTo(5f, 3.45f, 6.46f, 2f, 8.25f, 2f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(1.03f, 16.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.72f, 2.72f)
                horizontalLineToRelative(-7.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.69f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(4f, -4f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-4f, -4f)
                close()
                moveTo(10.5f, 13.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
            }
        }.build()
        return _DoorArrowRight32!!
    }

@Suppress("ObjectPropertyName")
private var _DoorArrowRight32: ImageVector? = null
