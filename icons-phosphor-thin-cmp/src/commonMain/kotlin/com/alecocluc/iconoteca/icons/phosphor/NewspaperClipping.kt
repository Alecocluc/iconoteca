package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NewspaperClipping: ImageVector
    get() {
        if (_NewspaperClipping != null) {
            return _NewspaperClipping!!
        }
        _NewspaperClipping = ImageVector.Builder(
            name = "NewspaperClipping",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 44f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 56f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 5.79f, 3.58f)
                lineTo(64f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(128f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 0f)
                lineTo(192f, 204.47f)
                lineToRelative(30.21f, 15.11f)
                arcTo(4.05f, 4.05f, 0f, false, false, 224f, 220f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveToRelative(4f, 165.53f)
                lineToRelative(-26.21f, -13.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(160f, 211.53f)
                lineToRelative(-30.21f, -15.11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(96f, 211.53f)
                lineTo(65.79f, 196.42f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                lineTo(36f, 209.53f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(196f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 196f, 112f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, true, 196f, 144f)
                close()
                moveTo(112f, 92f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 112f, 92f)
                close()
                moveToRelative(-4f, 64f)
                horizontalLineTo(68f)
                verticalLineTo(100f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _NewspaperClipping!!
    }

@Suppress("ObjectPropertyName")
private var _NewspaperClipping: ImageVector? = null
