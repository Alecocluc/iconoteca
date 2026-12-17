package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Couch24: ImageVector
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
                moveTo(16.75f, 4f)
                horizontalLineToRelative(-9.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.5f, 6.75f)
                verticalLineTo(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.46f, 3f)
                horizontalLineToRelative(8.08f)
                curveToRelative(0.24f, -1.7f, 1.7f, -3f, 3.46f, -3f)
                verticalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.75f, 4f)
                close()
                moveToRelative(0.25f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.43f, -1.1f, 2.61f, -2.5f, 2.74f)
                verticalLineToRelative(1.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(17f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.26f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 14.25f)
                verticalLineTo(11.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Couch24!!
    }

@Suppress("ObjectPropertyName")
private var _Couch24: ImageVector? = null
