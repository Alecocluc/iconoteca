package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bucket: ImageVector
    get() {
        if (_Bucket != null) {
            return _Bucket!!
        }
        _Bucket = ImageVector.Builder(
            name = "Bucket",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(443.7f, 208f)
                curveToRelative(2.7f, 4.7f, 4.3f, 10.2f, 4.3f, 16f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-5.1f, 0f)
                lineToRelative(-22.4f, 213f)
                curveToRelative(-2.6f, 24.4f, -23.2f, 43f, -47.8f, 43f)
                lineToRelative(-233.6f, 0f)
                curveToRelative(-24.6f, 0f, -45.2f, -18.5f, -47.8f, -43f)
                lineTo(37.1f, 256f)
                lineTo(32f, 256f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                curveToRelative(0f, -5.8f, 1.6f, -11.3f, 4.3f, -16f)
                lineToRelative(439.4f, 0f)
                close()
                moveTo(224f, -16f)
                curveToRelative(79.5f, 0f, 144f, 64.5f, 144f, 144f)
                lineToRelative(0f, 32f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                lineToRelative(0f, 32f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -32f)
                curveTo(80f, 48.5f, 144.5f, -16f, 224f, -16f)
                close()
            }
        }.build()
        return _Bucket!!
    }

@Suppress("ObjectPropertyName")
private var _Bucket: ImageVector? = null
