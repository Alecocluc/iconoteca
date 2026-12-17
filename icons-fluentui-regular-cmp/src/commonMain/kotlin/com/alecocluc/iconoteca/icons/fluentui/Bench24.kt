package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bench24: ImageVector
    get() {
        if (_Bench24 != null) {
            return _Bench24!!
        }
        _Bench24 = ImageVector.Builder(
            name = "Bench24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3f, 6.75f)
                verticalLineToRelative(5.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 4.9f)
                verticalLineToRelative(2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -4.9f)
                verticalLineToRelative(-5.3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(13.75f, 8f)
                horizontalLineToRelative(-15f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(12f)
                close()
                moveToRelative(1f, 3.5f)
                horizontalLineToRelative(-17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
            }
        }.build()
        return _Bench24!!
    }

@Suppress("ObjectPropertyName")
private var _Bench24: ImageVector? = null
