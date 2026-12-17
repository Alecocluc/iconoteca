package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Snowplow: ImageVector
    get() {
        if (_Snowplow != null) {
            return _Snowplow!!
        }
        _Snowplow = ImageVector.Builder(
            name = "Snowplow",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 160f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineTo(296.4f, 0f)
                curveToRelative(24.2f, 0f, 46.4f, 13.7f, 57.2f, 35.4f)
                lineToRelative(87.6f, 175.1f)
                curveToRelative(4.4f, 8.9f, 6.8f, 18.7f, 6.8f, 28.6f)
                lineToRelative(0f, 56.9f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -48.6f, 39.4f, -88f, 88f, -88f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 208f)
                curveToRelative(0f, 22.1f, 17.9f, 40f, 40f, 40f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                curveToRelative(-48.6f, 0f, -88f, -39.4f, -88f, -88f)
                lineToRelative(0f, -80f)
                lineToRelative(-63f, 0f)
                curveToRelative(9.5f, 16.5f, 15f, 35.6f, 15f, 56f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                lineToRelative(-224f, 0f)
                curveToRelative(-61.9f, 0f, -112f, -50.1f, -112f, -112f)
                curveToRelative(0f, -30.5f, 12.2f, -58.2f, 32f, -78.4f)
                lineTo(64f, 224f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                close()
                moveToRelative(91.7f, 34.9f)
                lineToRelative(43.6f, 29.1f)
                lineToRelative(113.2f, 0f)
                lineToRelative(-80f, -160f)
                lineToRelative(-104.4f, 0f)
                lineToRelative(0f, 108.8f)
                lineToRelative(27.7f, 22.1f)
                close()
                moveTo(416f, 400f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-224f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                reflectiveCurveToRelative(21.5f, 48f, 48f, 48f)
                lineToRelative(224f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                close()
                moveToRelative(-280f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(216f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
                moveTo(232f, 400f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
            }
        }.build()
        return _Snowplow!!
    }

@Suppress("ObjectPropertyName")
private var _Snowplow: ImageVector? = null
