package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTarget24: ImageVector
    get() {
        if (_DocumentTarget24 != null) {
            return _DocumentTarget24!!
        }
        _DocumentTarget24 = ImageVector.Builder(
            name = "DocumentTarget24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8.68f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, 2.5f, -2.75f)
                horizontalLineToRelative(0.07f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(5.01f, 5.01f, 0f, false, false, -2.94f, -2.94f)
                verticalLineToRelative(-0.06f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(0.06f)
                curveToRelative(-0.26f, 0.1f, -0.51f, 0.22f, -0.75f, 0.36f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(1.5f, 0.5f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.5f)
                lineToRelative(-6f, -6f)
                close()
                moveTo(7.25f, 12.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(0.57f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3.43f, 3.43f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.57f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.43f, 3.43f)
                verticalLineToRelative(0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.57f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 3.43f, -3.43f)
                horizontalLineToRelative(0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.57f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3.43f, -3.43f)
                verticalLineToRelative(-0.57f)
                close()
                moveToRelative(-3.5f, 4.75f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 5.5f, 0f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -5.5f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
            }
        }.build()
        return _DocumentTarget24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTarget24: ImageVector? = null
