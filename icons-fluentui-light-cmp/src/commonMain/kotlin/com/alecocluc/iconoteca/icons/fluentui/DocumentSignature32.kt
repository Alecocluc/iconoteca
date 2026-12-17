package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DocumentSignature32: ImageVector
    get() {
        if (_DocumentSignature32 != null) {
            return _DocumentSignature32!!
        }
        _DocumentSignature32 = ImageVector.Builder(
            name = "DocumentSignature32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.32f)
                lineToRelative(0.99f, -1f)
                horizontalLineTo(19f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3.07f)
                arcToRelative(2f, 2f, 0f, false, true, 0.88f, 0.52f)
                lineToRelative(7.2f, 7.19f)
                curveToRelative(0.36f, -0.14f, 0.75f, -0.23f, 1.14f, -0.26f)
                arcToRelative(3f, 3f, 0f, false, false, -0.1f, -0.1f)
                lineTo(18.6f, 2.87f)
                arcTo(3f, 3f, 0f, false, false, 16.46f, 2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(22f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(16f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-6.33f)
                lineToRelative(-1f, 1f)
                verticalLineTo(27f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(22.64f, 11.92f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                lineToRelative(-0.25f, 0.03f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(6f)
                curveToRelative(0f, -0.08f, 0f, -0.17f, 0.03f, -0.25f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _DocumentSignature32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature32: ImageVector? = null
