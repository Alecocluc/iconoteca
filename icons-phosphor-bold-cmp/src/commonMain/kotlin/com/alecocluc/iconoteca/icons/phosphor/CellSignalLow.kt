package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CellSignalLow: ImageVector
    get() {
        if (_CellSignalLow != null) {
            return _CellSignalLow!!
        }
        _CellSignalLow = ImageVector.Builder(
            name = "CellSignalLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(40f, 180f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, false, 40f, 180f)
                close()
            }
        }.build()
        return _CellSignalLow!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalLow: ImageVector? = null
