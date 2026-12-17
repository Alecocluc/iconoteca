package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 44.17f)
                verticalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(112f)
                arcTo(20f, 20f, 0f, false, false, 92f, 32f)
                verticalLineTo(44.17f)
                arcTo(52.05f, 52.05f, 0f, false, false, 44f, 96f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(52.05f, 52.05f, 0f, false, false, 164f, 44.17f)
                close()
                moveTo(112f, 20f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(44f)
                horizontalLineTo(100f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, true, 112f, 20f)
                close()
                moveToRelative(60f, 144f)
                horizontalLineTo(84f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveToRelative(-88f, 8f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(172f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(48f)
                horizontalLineTo(84f)
                close()
                moveToRelative(120f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(180f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(68f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(96f)
                arcTo(44.05f, 44.05f, 0f, false, true, 96f, 52f)
                horizontalLineToRelative(64f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                close()
                moveTo(148f, 88f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 148f, 88f)
                close()
            }
        }.build()
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null
