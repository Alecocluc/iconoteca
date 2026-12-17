package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Elevator: ImageVector
    get() {
        if (_Elevator != null) {
            return _Elevator!!
        }
        _Elevator = ImageVector.Builder(
            name = "Elevator",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(8.5f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(2.5f, 7f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineTo(13f)
                close()
                moveToRelative(6.52f, 0.76f)
                lineToRelative(-1.6f, 2.56f)
                curveToRelative(-0.2f, 0.31f, -0.65f, 0.31f, -0.85f, 0f)
                lineToRelative(-1.6f, -2.56f)
                curveToRelative(-0.2f, -0.33f, 0.04f, -0.76f, 0.43f, -0.76f)
                horizontalLineToRelative(3.2f)
                curveToRelative(0.39f, 0f, 0.63f, 0.43f, 0.42f, 0.76f)
                close()
                moveTo(17.1f, 11f)
                horizontalLineToRelative(-3.2f)
                curveToRelative(-0.39f, 0f, -0.63f, -0.43f, -0.42f, -0.77f)
                lineToRelative(1.6f, -2.56f)
                curveToRelative(0.2f, -0.31f, 0.65f, -0.31f, 0.85f, 0f)
                lineToRelative(1.6f, 2.56f)
                curveToRelative(0.2f, 0.34f, -0.04f, 0.77f, -0.43f, 0.77f)
                close()
            }
        }.build()
        return _Elevator!!
    }

@Suppress("ObjectPropertyName")
private var _Elevator: ImageVector? = null
