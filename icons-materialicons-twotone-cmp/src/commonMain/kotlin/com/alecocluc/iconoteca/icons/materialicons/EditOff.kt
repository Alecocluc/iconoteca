package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EditOff: ImageVector
    get() {
        if (_EditOff != null) {
            return _EditOff!!
        }
        _EditOff = ImageVector.Builder(
            name = "EditOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 18.08f)
                verticalLineTo(19f)
                horizontalLineToRelative(0.92f)
                lineToRelative(5.12f, -5.12f)
                lineToRelative(-0.92f, -0.92f)
                lineTo(5f, 18.08f)
                close()
                moveToRelative(9.06f, -9.06f)
                lineToRelative(-1.11f, 1.11f)
                lineToRelative(0.92f, 0.92f)
                lineToRelative(1.11f, -1.11f)
                lineToRelative(-0.92f, -0.92f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.06f, 9.02f)
                lineToRelative(0.92f, 0.92f)
                lineToRelative(-1.11f, 1.11f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.52f, -2.52f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(-2.52f, 2.52f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.12f, -1.1f)
                close()
                moveToRelative(6.65f, -1.98f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.34f, -2.34f)
                curveToRelative(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f)
                reflectiveCurveToRelative(-0.51f, 0.1f, -0.7f, 0.29f)
                lineToRelative(-1.83f, 1.83f)
                lineToRelative(3.75f, 3.75f)
                lineToRelative(1.83f, -1.83f)
                close()
                moveTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(7.32f, 7.32f)
                lineTo(3f, 17.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.75f)
                lineToRelative(5.71f, -5.71f)
                lineToRelative(7.32f, 7.32f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                close()
                moveTo(5.92f, 19f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.92f)
                lineToRelative(5.13f, -5.13f)
                lineToRelative(0.92f, 0.92f)
                lineTo(5.92f, 19f)
                close()
            }
        }.build()
        return _EditOff!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff: ImageVector? = null
