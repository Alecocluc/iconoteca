package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clover32: ImageVector
    get() {
        if (_Clover32 != null) {
            return _Clover32!!
        }
        _Clover32 = ImageVector.Builder(
            name = "Clover32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 8.5f, 2f)
                close()
                moveTo(4f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                verticalLineTo(13f)
                horizontalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4f, 8.5f)
                close()
                moveTo(8.5f, 30f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, 0f, -13f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 8.5f, 30f)
                close()
                moveTo(4f, 23.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 4f, 23.5f)
                close()
                moveToRelative(26f, -15f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -13f, 0f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5.5f)
                arcTo(6.5f, 6.5f, 0f, false, false, 30f, 8.5f)
                close()
                moveTo(23.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                horizontalLineTo(19f)
                verticalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 23.5f, 4f)
                close()
                moveToRelative(0f, 26f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                close()
                moveToRelative(4.5f, -6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                verticalLineTo(19f)
                horizontalLineToRelative(4.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                close()
            }
        }.build()
        return _Clover32!!
    }

@Suppress("ObjectPropertyName")
private var _Clover32: ImageVector? = null
