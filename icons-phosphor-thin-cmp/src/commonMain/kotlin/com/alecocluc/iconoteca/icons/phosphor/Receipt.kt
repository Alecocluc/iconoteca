package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Receipt: ImageVector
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
                moveTo(180f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(96f)
                arcTo(4f, 4f, 0f, false, true, 180f, 104f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(52f, -76f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(4.05f, 4.05f, 0f, false, true, -1.79f, -0.42f)
                lineTo(192f, 196.47f)
                lineToRelative(-30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, 0f)
                lineTo(128f, 196.47f)
                lineTo(97.79f, 211.58f)
                arcToRelative(4f, 4f, 0f, false, true, -3.58f, 0f)
                lineTo(64f, 196.47f)
                lineTo(33.79f, 211.58f)
                arcTo(4f, 4f, 0f, false, true, 28f, 208f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 56f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(201.53f)
                lineToRelative(26.21f, -13.11f)
                arcToRelative(4f, 4f, 0f, false, true, 3.58f, 0f)
                lineTo(96f, 203.53f)
                lineToRelative(30.21f, -15.11f)
                arcToRelative(4f, 4f, 0f, false, true, 3.58f, 0f)
                lineTo(160f, 203.53f)
                lineToRelative(30.21f, -15.11f)
                arcToRelative(4f, 4f, 0f, false, true, 3.58f, 0f)
                lineTo(220f, 201.53f)
                close()
            }
        }.build()
        return _Receipt!!
    }

@Suppress("ObjectPropertyName")
private var _Receipt: ImageVector? = null
