package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SelectionPlus: ImageVector
    get() {
        if (_SelectionPlus != null) {
            return _SelectionPlus!!
        }
        _SelectionPlus = ImageVector.Builder(
            name = "SelectionPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 40f)
                close()
                moveToRelative(-6f, 170f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(210f, 48f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcTo(2f, 2f, 0f, false, true, 210f, 48f)
                close()
                moveToRelative(6f, 58f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 216f, 106f)
                close()
                moveTo(40f, 150f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 40f, 150f)
                close()
                moveToRelative(32f, 60f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(72f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(240f, 210f)
                horizontalLineTo(222f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(222f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _SelectionPlus!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionPlus: ImageVector? = null
