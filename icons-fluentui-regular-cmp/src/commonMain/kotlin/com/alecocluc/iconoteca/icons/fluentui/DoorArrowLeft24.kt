package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoorArrowLeft24: ImageVector
    get() {
        if (_DoorArrowLeft24 != null) {
            return _DoorArrowLeft24!!
        }
        _DoorArrowLeft24 = ImageVector.Builder(
            name = "DoorArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 2f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(6.56f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -1.08f, -1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.83f)
                curveToRelative(0.52f, 0.08f, 1.03f, 0.22f, 1.5f, 0.42f)
                verticalLineTo(4.25f)
                curveTo(20f, 3.01f, 19f, 2f, 17.75f, 2f)
                horizontalLineTo(6.25f)
                close()
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(3.5f, -5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-4.8f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineTo(15.71f, 17f)
                horizontalLineToRelative(4.79f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveTo(8.5f, 13.25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _DoorArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _DoorArrowLeft24: ImageVector? = null
