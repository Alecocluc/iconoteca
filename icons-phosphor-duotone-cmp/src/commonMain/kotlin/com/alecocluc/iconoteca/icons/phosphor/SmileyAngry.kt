package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SmileyAngry: ImageVector
    get() {
        if (_SmileyAngry != null) {
            return _SmileyAngry!!
        }
        _SmileyAngry = ImageVector.Builder(
            name = "SmileyAngry",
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
                moveTo(92f, 152f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 152f)
                close()
                moveToRelative(72f, -24f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 128f)
                close()
                moveToRelative(68f, 0f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
                moveTo(171.56f, 81.34f)
                lineTo(128f, 110.39f)
                lineToRelative(-43.56f, -29f)
                arcToRelative(8f, 8f, 0f, true, false, -8.88f, 13.32f)
                lineToRelative(48f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 8.88f, 0f)
                lineToRelative(48f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -8.88f, -13.32f)
                close()
                moveToRelative(-15.13f, 96f)
                curveTo(148f, 171.73f, 139.94f, 168f, 128f, 168f)
                reflectiveCurveToRelative(-20f, 3.73f, -28.43f, 9.34f)
                arcToRelative(8f, 8f, 0f, false, false, 8.86f, 13.32f)
                curveTo(114.93f, 186.34f, 120f, 184f, 128f, 184f)
                reflectiveCurveToRelative(13.07f, 2.34f, 19.57f, 6.66f)
                arcToRelative(8f, 8f, 0f, true, false, 8.86f, -13.32f)
                close()
            }
        }.build()
        return _SmileyAngry!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyAngry: ImageVector? = null
