package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CellSignalMedium: ImageVector
    get() {
        if (_CellSignalMedium != null) {
            return _CellSignalMedium!!
        }
        _CellSignalMedium = ImageVector.Builder(
            name = "CellSignalMedium",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 112f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(80f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 80f, 144f)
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
        return _CellSignalMedium!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalMedium: ImageVector? = null
