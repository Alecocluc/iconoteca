package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditProhibited16: ImageVector
    get() {
        if (_EditProhibited16 != null) {
            return _EditProhibited16!!
        }
        _EditProhibited16 = ImageVector.Builder(
            name = "EditProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.24f, 1.76f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.71f, 0f)
                lineTo(2.66f, 9.64f)
                curveToRelative(-0.38f, 0.37f, -0.64f, 0.84f, -0.78f, 1.35f)
                lineToRelative(-0.86f, 3.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(3.39f, -0.86f)
                curveToRelative(0.36f, -0.1f, 0.69f, -0.25f, 0.98f, -0.46f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.5f, -0.88f)
                curveToRelative(-0.21f, 0.17f, -0.46f, 0.3f, -0.73f, 0.37f)
                lineToRelative(-2.57f, 0.66f)
                lineToRelative(0.66f, -2.57f)
                curveToRelative(0.09f, -0.34f, 0.27f, -0.65f, 0.51f, -0.9f)
                lineTo(5.5f, 8.21f)
                arcTo(5.52f, 5.52f, 0f, false, true, 8.2f, 5.5f)
                lineToRelative(1.55f, -1.54f)
                lineTo(10.8f, 5f)
                curveToRelative(0.65f, 0.03f, 1.27f, 0.18f, 1.84f, 0.42f)
                lineToRelative(-2.18f, -2.18f)
                lineToRelative(0.78f, -0.78f)
                arcToRelative(1.62f, 1.62f, 0f, true, true, 2.29f, 2.3f)
                lineToRelative(-0.74f, 0.73f)
                curveToRelative(0.32f, 0.14f, 0.62f, 0.32f, 0.9f, 0.52f)
                lineToRelative(0.55f, -0.55f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.6f, -2.8f)
                lineToRelative(-4.9f, 4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, true, -0.7f, -2.1f)
                close()
                moveToRelative(3.5f, 3.5f)
                curveToRelative(-0.79f, 0f, -1.51f, -0.26f, -2.1f, -0.7f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.8f, 5.6f)
                close()
            }
        }.build()
        return _EditProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _EditProhibited16: ImageVector? = null
