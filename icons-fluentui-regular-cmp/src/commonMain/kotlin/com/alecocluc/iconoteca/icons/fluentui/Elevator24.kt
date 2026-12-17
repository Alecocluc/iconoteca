package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Elevator24: ImageVector
    get() {
        if (_Elevator24 != null) {
            return _Elevator24!!
        }
        _Elevator24 = ImageVector.Builder(
            name = "Elevator24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.03f, 8.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-1.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(0.47f, -0.47f)
                verticalLineToRelative(2.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.94f)
                lineToRelative(0.47f, 0.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(8.03f, 8.97f)
                close()
                moveToRelative(6.19f, 4.06f)
                lineToRelative(1.75f, 1.75f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(1.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-0.47f, 0.47f)
                verticalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(2.94f)
                lineToRelative(-0.47f, -0.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                close()
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(9.5f)
                curveTo(2f, 18.55f, 3.46f, 20f, 5.25f, 20f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(3.5f, 7.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(9.25f, -1.75f)
                horizontalLineToRelative(6f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _Elevator24!!
    }

@Suppress("ObjectPropertyName")
private var _Elevator24: ImageVector? = null
