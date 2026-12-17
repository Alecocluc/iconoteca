package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonDotsFromLine: ImageVector
    get() {
        if (_PersonDotsFromLine != null) {
            return _PersonDotsFromLine!!
        }
        _PersonDotsFromLine = ImageVector.Builder(
            name = "PersonDotsFromLine",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 72f)
                arcToRelative(72f, 72f, 0f, true, true, 144f, 0f)
                arcToRelative(72f, 72f, 0f, true, true, -144f, 0f)
                close()
                moveTo(160f, 299.3f)
                curveToRelative(-19.9f, 22.6f, -32f, 52.2f, -32f, 84.7f)
                lineToRelative(0f, 32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -106f, 86f, -192f, 192f, -192f)
                reflectiveCurveToRelative(192f, 86f, 192f, 192f)
                lineToRelative(0f, 32f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -32.5f, -12.1f, -62.1f, -32f, -84.7f)
                lineToRelative(0f, 116.7f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, -116.7f)
                close()
                moveTo(232f, 384f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, -48f)
                arcToRelative(24f, 24f, 0f, true, false, 0f, 48f)
                close()
                moveToRelative(88f, -104f)
                arcToRelative(24f, 24f, 0f, true, false, -48f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, 48f, 0f)
                close()
                moveTo(24f, 464f)
                lineToRelative(464f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(24f, 512f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
                moveTo(64f, 184f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(424f, 72f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
            }
        }.build()
        return _PersonDotsFromLine!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDotsFromLine: ImageVector? = null
