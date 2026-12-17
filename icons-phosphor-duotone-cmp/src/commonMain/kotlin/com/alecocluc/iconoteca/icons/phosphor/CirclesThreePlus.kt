package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CirclesThreePlus: ImageVector
    get() {
        if (_CirclesThreePlus != null) {
            return _CirclesThreePlus!!
        }
        _CirclesThreePlus = ImageVector.Builder(
            name = "CirclesThreePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(112f, 80f)
                arcTo(32f, 32f, 0f, true, true, 80f, 48f)
                arcTo(32f, 32f, 0f, false, true, 112f, 80f)
                close()
                moveToRelative(64f, -32f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 48f)
                close()
                moveTo(80f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 80f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 40f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 80f, 40f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 104f)
                close()
                moveToRelative(96f, 16f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcTo(40f, 40f, 0f, false, false, 176f, 120f)
                close()
                moveToRelative(0f, -64f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 56f)
                close()
                moveTo(80f, 136f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 80f, 136f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 200f)
                close()
                moveToRelative(136f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(184f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(184f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                verticalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 216f, 176f)
                close()
            }
        }.build()
        return _CirclesThreePlus!!
    }

@Suppress("ObjectPropertyName")
private var _CirclesThreePlus: ImageVector? = null
