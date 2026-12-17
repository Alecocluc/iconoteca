package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Receipt: ImageVector
    get() {
        if (_Receipt != null) {
            return _Receipt!!
        }
        _Receipt = ImageVector.Builder(
            name = "Receipt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(68f, 100f)
                arcTo(12f, 12f, 0f, false, true, 80f, 88f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 68f, 100f)
                close()
                moveToRelative(12f, 52f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(236f, 56f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -17.37f, 10.73f)
                lineTo(192f, 205.42f)
                lineToRelative(-26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, true, -10.74f, 0f)
                lineTo(128f, 205.42f)
                lineToRelative(-26.63f, 13.31f)
                arcToRelative(12f, 12f, 0f, false, true, -10.74f, 0f)
                lineTo(64f, 205.42f)
                lineTo(37.37f, 218.73f)
                arcTo(12f, 12f, 0f, false, true, 20f, 208f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, true, 40f, 36f)
                horizontalLineTo(216f)
                arcTo(20f, 20f, 0f, false, true, 236f, 56f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(44f)
                verticalLineTo(188.58f)
                lineToRelative(14.63f, -7.31f)
                arcToRelative(12f, 12f, 0f, false, true, 10.74f, 0f)
                lineTo(96f, 194.58f)
                lineToRelative(26.63f, -13.31f)
                arcToRelative(12f, 12f, 0f, false, true, 10.74f, 0f)
                lineTo(160f, 194.58f)
                lineToRelative(26.63f, -13.31f)
                arcToRelative(12f, 12f, 0f, false, true, 10.74f, 0f)
                lineTo(212f, 188.58f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null
