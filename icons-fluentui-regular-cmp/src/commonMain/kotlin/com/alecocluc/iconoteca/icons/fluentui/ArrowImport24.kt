package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowImport24: ImageVector
    get() {
        if (_ArrowImport24 != null) {
            return _ArrowImport24!!
        }
        _ArrowImport24 = ImageVector.Builder(
            name = "ArrowImport24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 4.5f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(5.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-8.6f, 1.8f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(5f, 5f)
                curveToRelative(0.26f, 0.26f, 0.29f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-5f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.97f)
                lineToRelative(0.07f, -0.09f)
                lineToRelative(3.71f, -3.72f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.64f)
                lineToRelative(-0.01f, -0.1f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.75f)
                horizontalLineTo(16.45f)
                lineToRelative(-3.73f, -3.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(-0.07f, 0.08f)
                close()
            }
        }.build()
        return _ArrowImport24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowImport24: ImageVector? = null
