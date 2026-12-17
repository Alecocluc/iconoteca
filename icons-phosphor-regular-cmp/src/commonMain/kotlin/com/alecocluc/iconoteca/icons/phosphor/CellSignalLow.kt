package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CellSignalLow: ImageVector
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
                moveTo(88f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(40f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                arcTo(8f, 8f, 0f, false, false, 40f, 184f)
                close()
            }
        }.build()
        return _CellSignalLow!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalLow: ImageVector? = null
