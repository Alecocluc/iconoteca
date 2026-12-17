package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudAdd24: ImageVector
    get() {
        if (_CloudAdd24 != null) {
            return _CloudAdd24!!
        }
        _CloudAdd24 = ImageVector.Builder(
            name = "CloudAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.08f, 8.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.05f, 4.97f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10.02f, 17f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
                moveTo(22f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                close()
            }
        }.build()
        return _CloudAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudAdd24: ImageVector? = null
