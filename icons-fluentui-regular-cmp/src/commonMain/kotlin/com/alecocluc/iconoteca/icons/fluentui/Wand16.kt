package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wand16: ImageVector
    get() {
        if (_Wand16 != null) {
            return _Wand16!!
        }
        _Wand16 = ImageVector.Builder(
            name = "Wand16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-10f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.5f)
                close()
                moveTo(8.73f, 4.56f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, 2.7f, 2.71f)
                lineToRelative(-7.16f, 7.17f)
                arcToRelative(1.91f, 1.91f, 0f, false, true, -2.71f, -2.7f)
                lineToRelative(7.17f, -7.18f)
                close()
                moveToRelative(-0.48f, 1.9f)
                lineToRelative(-5.98f, 5.98f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, 1.29f, 1.3f)
                lineToRelative(5.98f, -5.99f)
                lineToRelative(-1.29f, -1.3f)
                close()
                moveToRelative(2f, 0.58f)
                lineToRelative(0.48f, -0.48f)
                arcToRelative(0.91f, 0.91f, 0f, true, false, -1.3f, -1.29f)
                lineToRelative(-0.47f, 0.48f)
                lineToRelative(1.29f, 1.3f)
                close()
            }
        }.build()
        return _Wand16!!
    }

@Suppress("ObjectPropertyName")
private var _Wand16: ImageVector? = null
