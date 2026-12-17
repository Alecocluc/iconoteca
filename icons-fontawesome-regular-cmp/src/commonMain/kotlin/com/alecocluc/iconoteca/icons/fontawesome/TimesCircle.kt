package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.TimesCircle: ImageVector
    get() {
        if (_TimesCircle != null) {
            return _TimesCircle!!
        }
        _TimesCircle = ImageVector.Builder(
            name = "TimesCircle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(167f, 167f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(55f, 55f)
                lineToRelative(-55f, 55f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(24.6f, 9.4f, 33.9f, 0f)
                lineToRelative(55f, -55f)
                lineToRelative(55f, 55f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-55f, -55f)
                lineToRelative(55f, -55f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineToRelative(-55f, 55f)
                lineToRelative(-55f, -55f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                close()
            }
        }.build()
        return _TimesCircle!!
    }

@Suppress("ObjectPropertyName")
private var _TimesCircle: ImageVector? = null
