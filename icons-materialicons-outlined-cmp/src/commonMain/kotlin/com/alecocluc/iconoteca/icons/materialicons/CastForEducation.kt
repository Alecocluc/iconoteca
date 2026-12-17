package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CastForEducation: ImageVector
    get() {
        if (_CastForEducation != null) {
            return _CastForEducation!!
        }
        _CastForEducation = ImageVector.Builder(
            name = "CastForEducation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(1f, 18f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                close()
                moveToRelative(0f, -4f)
                verticalLineToRelative(2f)
                curveToRelative(2.76f, 0f, 5f, 2.24f, 5f, 5f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                close()
                moveToRelative(0f, -4f)
                verticalLineToRelative(2f)
                arcToRelative(9f, 9f, 0f, false, true, 9f, 9f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, -6.08f, -4.93f, -11f, -11f, -11f)
                close()
                moveToRelative(10f, 1.09f)
                verticalLineToRelative(2f)
                lineTo(14.5f, 15f)
                lineToRelative(3.5f, -1.91f)
                verticalLineToRelative(-2f)
                lineTo(14.5f, 13f)
                lineTo(11f, 11.09f)
                close()
                moveTo(14.5f, 6f)
                lineTo(9f, 9f)
                lineToRelative(5.5f, 3f)
                lineTo(20f, 9f)
                lineToRelative(-5.5f, -3f)
                close()
            }
        }.build()
        return _CastForEducation!!
    }

@Suppress("ObjectPropertyName")
private var _CastForEducation: ImageVector? = null
