package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clover20: ImageVector
    get() {
        if (_Clover20 != null) {
            return _Clover20!!
        }
        _Clover20 = ImageVector.Builder(
            name = "Clover20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 2f)
                close()
                moveTo(3f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(8f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 5.5f)
                close()
                moveTo(5.5f, 17f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5.5f, 17f)
                close()
                moveTo(3f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 13.5f)
                close()
                moveToRelative(14f, -8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcTo(3.5f, 3.5f, 0f, false, false, 17f, 5.5f)
                close()
                moveTo(13.5f, 3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineTo(11f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 3f)
                close()
                moveToRelative(0f, 14f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                close()
                moveToRelative(2.5f, -3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                close()
            }
        }.build()
        return _Clover20!!
    }

@Suppress("ObjectPropertyName")
private var _Clover20: ImageVector? = null
