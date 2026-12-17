package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WarningOctagon: ImageVector
    get() {
        if (_WarningOctagon != null) {
            return _WarningOctagon!!
        }
        _WarningOctagon = ImageVector.Builder(
            name = "WarningOctagon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(124f, 136f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(228f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(12f, 12f, 0f, false, true, -3.51f, 8.49f)
                lineToRelative(-51.55f, 51.55f)
                arcToRelative(12f, 12f, 0f, false, true, -8.49f, 3.51f)
                horizontalLineTo(91.55f)
                arcToRelative(12f, 12f, 0f, false, true, -8.49f, -3.51f)
                lineTo(31.51f, 172.94f)
                arcTo(12f, 12f, 0f, false, true, 28f, 164.45f)
                verticalLineTo(91.55f)
                arcToRelative(12f, 12f, 0f, false, true, 3.51f, -8.49f)
                lineTo(83.06f, 31.51f)
                arcTo(12f, 12f, 0f, false, true, 91.55f, 28f)
                horizontalLineToRelative(72.9f)
                arcToRelative(12f, 12f, 0f, false, true, 8.49f, 3.51f)
                lineToRelative(51.55f, 51.55f)
                arcTo(12f, 12f, 0f, false, true, 228f, 91.55f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineTo(167.28f, 37.17f)
                arcTo(4.06f, 4.06f, 0f, false, false, 164.45f, 36f)
                horizontalLineTo(91.55f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, -2.83f, 1.17f)
                lineTo(37.17f, 88.72f)
                arcTo(4f, 4f, 0f, false, false, 36f, 91.55f)
                verticalLineToRelative(72.9f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.83f)
                lineToRelative(51.55f, 51.55f)
                arcTo(4.06f, 4.06f, 0f, false, false, 91.55f, 220f)
                horizontalLineToRelative(72.9f)
                arcToRelative(4.06f, 4.06f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(51.55f, -51.55f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, -2.83f)
                close()
                moveTo(128f, 164f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 164f)
                close()
            }
        }.build()
        return _WarningOctagon!!
    }

@Suppress("ObjectPropertyName")
private var _WarningOctagon: ImageVector? = null
