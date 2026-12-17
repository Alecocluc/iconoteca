package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CellSignalMedium: ImageVector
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
                moveTo(124f, 112f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(80f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 80f, 148f)
                close()
                moveTo(40f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4f, 4f, 0f, false, false, 40f, 188f)
                close()
            }
        }.build()
        return _CellSignalMedium!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalMedium: ImageVector? = null
