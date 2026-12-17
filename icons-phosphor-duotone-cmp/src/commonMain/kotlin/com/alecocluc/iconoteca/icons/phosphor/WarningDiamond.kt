package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WarningDiamond: ImageVector
    get() {
        if (_WarningDiamond != null) {
            return _WarningDiamond!!
        }
        _WarningDiamond = ImageVector.Builder(
            name = "WarningDiamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(229.67f, 133.62f)
                lineToRelative(-96f, 96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, -11.24f, 0f)
                lineToRelative(-96f, -96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 0f, -11.24f)
                lineToRelative(96.05f, -96f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 11.24f, 0f)
                lineToRelative(96f, 96.05f)
                arcTo(7.94f, 7.94f, 0f, false, true, 229.67f, 133.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 128f, 72f)
                close()
                moveTo(116f, 172f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 116f, 172f)
                close()
                moveToRelative(124f, -44f)
                arcToRelative(15.85f, 15.85f, 0f, false, true, -4.67f, 11.28f)
                lineToRelative(-96.05f, 96.06f)
                arcToRelative(16f, 16f, 0f, false, true, -22.56f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.56f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, true, 22.56f, 0f)
                lineToRelative(96.05f, 96.06f)
                arcTo(15.85f, 15.85f, 0f, false, true, 240f, 128f)
                close()
                moveToRelative(-16f, 0f)
                lineTo(128f, 32f)
                lineTo(32f, 128f)
                lineTo(128f, 224f)
                horizontalLineToRelative(0f)
                close()
            }
        }.build()
        return _WarningDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _WarningDiamond: ImageVector? = null
