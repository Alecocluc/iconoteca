package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CellSignalX: ImageVector
    get() {
        if (_CellSignalX != null) {
            return _CellSignalX!!
        }
        _CellSignalX = ImageVector.Builder(
            name = "CellSignalX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 191.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(184f, 193f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(167f, 176f)
                lineToRelative(-15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(184f, 159f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(201f, 176f)
                close()
                moveTo(160f, 124f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, false, 160f, 124f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(80f)
                arcTo(12f, 12f, 0f, false, false, 200f, 124f)
                close()
                moveToRelative(-80f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(112f)
                arcTo(12f, 12f, 0f, false, false, 120f, 100f)
                close()
                moveTo(80f, 140f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 80f, 140f)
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
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
