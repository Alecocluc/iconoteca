package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentOnePageMultiple24: ImageVector
    get() {
        if (_DocumentOnePageMultiple24 != null) {
            return _DocumentOnePageMultiple24!!
        }
        _DocumentOnePageMultiple24 = ImageVector.Builder(
            name = "DocumentOnePageMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(7f, 15.25f)
                curveToRelative(0f, -0.41f, 0.33f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(7.75f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-1.5f, -8f)
                curveTo(5.01f, 2f, 4f, 3f, 4f, 4.25f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(5.5f, 4.25f)
                verticalLineToRelative(-0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.67f)
                horizontalLineToRelative(9f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-13f)
                close()
                moveTo(6.63f, 20.5f)
                curveToRelative(0.3f, 0.87f, 1.14f, 1.5f, 2.12f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 20f, 17.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.98f, -0.63f, -1.81f, -1.5f, -2.12f)
                verticalLineToRelative(12.62f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.63f)
                close()
            }
        }.build()
        return _DocumentOnePageMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePageMultiple24: ImageVector? = null
