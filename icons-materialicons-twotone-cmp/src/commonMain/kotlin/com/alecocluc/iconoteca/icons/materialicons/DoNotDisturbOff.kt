package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.DoNotDisturbOff: ImageVector
    get() {
        if (_DoNotDisturbOff != null) {
            return _DoNotDisturbOff!!
        }
        _DoNotDisturbOff = ImageVector.Builder(
            name = "DoNotDisturbOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.17f)
                lineTo(5.12f, 7.94f)
                arcTo(7.932f, 7.932f, 0f, false, false, 4f, 12f)
                curveToRelative(0f, 4.41f, 3.59f, 8f, 8f, 8f)
                curveToRelative(1.48f, 0f, 2.86f, -0.41f, 4.06f, -1.12f)
                lineTo(10.17f, 13f)
                horizontalLineTo(7f)
                close()
                moveToRelative(5f, -9f)
                curveToRelative(-1.48f, 0f, -2.86f, 0.41f, -4.06f, 1.12f)
                lineTo(13.83f, 11f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1.17f)
                lineToRelative(3.06f, 3.06f)
                curveToRelative(0.7f, -1.2f, 1.11f, -2.58f, 1.11f, -4.06f)
                curveToRelative(0f, -4.41f, -3.59f, -8f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                curveToRelative(0f, 1.48f, -0.41f, 2.86f, -1.12f, 4.06f)
                lineToRelative(1.46f, 1.46f)
                arcTo(9.967f, 9.967f, 0f, false, false, 22f, 12f)
                curveToRelative(0f, -5.52f, -4.48f, -10f, -10f, -10f)
                curveToRelative(-2.04f, 0f, -3.93f, 0.61f, -5.51f, 1.66f)
                lineToRelative(1.46f, 1.46f)
                arcTo(7.869f, 7.869f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(5f, 9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(17f)
                close()
                moveTo(1.39f, 4.22f)
                lineToRelative(2.27f, 2.27f)
                arcTo(9.91f, 9.91f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.04f, 0f, 3.93f, -0.61f, 5.51f, -1.66f)
                lineToRelative(2.27f, 2.27f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                close()
                moveToRelative(3.73f, 3.72f)
                lineTo(8.17f, 11f)
                horizontalLineTo(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.17f)
                lineToRelative(5.88f, 5.88f)
                arcTo(7.869f, 7.869f, 0f, false, true, 12f, 20f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                curveToRelative(0f, -1.48f, 0.41f, -2.86f, 1.12f, -4.06f)
                close()
            }
        }.build()
        return _DoNotDisturbOff!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotDisturbOff: ImageVector? = null
