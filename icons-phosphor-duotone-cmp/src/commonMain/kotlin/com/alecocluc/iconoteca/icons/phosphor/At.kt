package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.At: ImageVector
    get() {
        if (_At != null) {
            return _At!!
        }
        _At = ImageVector.Builder(
            name = "At",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcToRelative(104f, 104f, 0f, false, false, 0f, 208f)
                curveToRelative(21.51f, 0f, 44.1f, -6.48f, 60.43f, -17.33f)
                arcToRelative(8f, 8f, 0f, false, false, -8.86f, -13.33f)
                curveTo(166f, 210.38f, 146.21f, 216f, 128f, 216f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                curveToRelative(0f, 26.45f, -10.88f, 32f, -20f, 32f)
                reflectiveCurveToRelative(-20f, -5.55f, -20f, -32f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(4.26f)
                arcToRelative(48f, 48f, 0f, true, false, 5.93f, 65.1f)
                curveToRelative(6f, 12f, 16.35f, 18.64f, 30.07f, 18.64f)
                curveToRelative(22.54f, 0f, 36f, -17.94f, 36f, -48f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 136f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
        return _At!!
    }

@Suppress("ObjectPropertyName")
private var _At: ImageVector? = null
