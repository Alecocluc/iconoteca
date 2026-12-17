package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Couch24: ImageVector
    get() {
        if (_Couch24 != null) {
            return _Couch24!!
        }
        _Couch24 = ImageVector.Builder(
            name = "Couch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.5f, 6.75f)
                verticalLineToRelative(1.34f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 11.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.43f, 1.1f, 2.61f, 2.5f, 2.74f)
                verticalLineToRelative(1.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.26f)
                curveToRelative(1.4f, -0.13f, 2.5f, -1.3f, 2.5f, -2.74f)
                verticalLineToRelative(-3f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.5f, -3.16f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.75f, 4f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(12f, 11.5f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-3f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                close()
                moveTo(18f, 8.09f)
                arcTo(3.25f, 3.25f, 0f, false, false, 15.5f, 11f)
                horizontalLineToRelative(-7f)
                arcTo(3.25f, 3.25f, 0f, false, false, 6f, 8.09f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(1.34f)
                close()
            }
        }.build()
        return _Couch24!!
    }

@Suppress("ObjectPropertyName")
private var _Couch24: ImageVector? = null
