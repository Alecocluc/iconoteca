package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ProjectionScreen24: ImageVector
    get() {
        if (_ProjectionScreen24 != null) {
            return _ProjectionScreen24!!
        }
        _ProjectionScreen24 = ImageVector.Builder(
            name = "ProjectionScreen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 5.91f)
                verticalLineToRelative(7.34f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 17f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(4.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21f, 13.25f)
                verticalLineTo(5.91f)
                arcTo(1.5f, 1.5f, 0f, false, false, 20.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(7.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _ProjectionScreen24!!
    }

@Suppress("ObjectPropertyName")
private var _ProjectionScreen24: ImageVector? = null
