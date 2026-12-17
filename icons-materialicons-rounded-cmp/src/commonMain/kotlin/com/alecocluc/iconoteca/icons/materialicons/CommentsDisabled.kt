package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.CommentsDisabled: ImageVector
    get() {
        if (_CommentsDisabled != null) {
            return _CommentsDisabled!!
        }
        _CommentsDisabled = ImageVector.Builder(
            name = "CommentsDisabled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.39f, 2.81f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(0.61f, 0.61f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(11.17f)
                lineToRelative(4.61f, 4.61f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0f)
                close()
                moveToRelative(4.99f, 6.4f)
                lineTo(8.17f, 11f)
                horizontalLineTo(7f)
                arcToRelative(1.003f, 1.003f, 0f, false, true, -0.62f, -1.79f)
                close()
                moveTo(7f, 14f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(7f)
                close()
                moveToRelative(7.83f, -2f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-5.17f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(8.83f)
                lineToRelative(-4f, -4f)
                horizontalLineTo(20f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(15.17f)
                lineTo(16.83f, 14f)
                horizontalLineTo(17f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2.17f)
                close()
            }
        }.build()
        return _CommentsDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _CommentsDisabled: ImageVector? = null
