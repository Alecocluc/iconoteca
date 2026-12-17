package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSignature24: ImageVector
    get() {
        if (_DocumentSignature24 != null) {
            return _DocumentSignature24!!
        }
        _DocumentSignature24 = ImageVector.Builder(
            name = "DocumentSignature24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4.35f)
                lineToRelative(-2.86f, 2.86f)
                curveToRelative(-0.47f, 0.47f, -1.07f, 0.8f, -1.71f, 0.97f)
                lineToRelative(-1.83f, 0.46f)
                curveToRelative(-0.95f, 0.24f, -1.84f, -0.2f, -2.3f, -0.94f)
                horizontalLineTo(7.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.3f)
                lineToRelative(0.01f, -0.1f)
                lineToRelative(0.46f, -1.82f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                lineTo(16.36f, 10f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(6.7f, -0.3f)
                lineToRelative(-0.3f, 0.26f)
                lineToRelative(-0.54f, 0.54f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.5f)
                lineToRelative(5.2f, 5.2f)
                close()
                moveToRelative(0.4f, 0.97f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _DocumentSignature24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature24: ImageVector? = null
