package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AutoFitHeight24: ImageVector
    get() {
        if (_AutoFitHeight24 != null) {
            return _AutoFitHeight24!!
        }
        _AutoFitHeight24 = ImageVector.Builder(
            name = "AutoFitHeight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.35f, 10.7f)
                lineToRelative(0.1f, 0.09f)
                lineToRelative(0.8f, 0.8f)
                verticalLineTo(9.4f)
                lineToRelative(-0.8f, 0.8f)
                lineToRelative(-0.1f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(0.09f, -0.1f)
                lineToRelative(2.35f, -2.36f)
                curveToRelative(0.18f, -0.27f, 0.5f, -0.44f, 0.86f, -0.44f)
                curveToRelative(0.32f, 0f, 0.62f, 0.14f, 0.8f, 0.37f)
                horizontalLineToRelative(0.01f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.36f, 2.36f)
                lineToRelative(0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.01f, 1.18f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.1f, 0.12f)
                lineToRelative(-0.1f, 0.09f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(1f, 1f, 0f, false, true, -1.18f, 0.01f)
                lineToRelative(-0.12f, -0.1f)
                lineToRelative(-0.8f, -0.8f)
                verticalLineToRelative(5.18f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, -0.1f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.1f, 0.09f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 1.3f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-2.35f, 2.36f)
                curveToRelative(-0.18f, 0.27f, -0.5f, 0.44f, -0.86f, 0.44f)
                curveToRelative(-0.35f, 0f, -0.68f, -0.17f, -0.86f, -0.44f)
                lineTo(9.04f, 15.2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, -1.51f)
                horizontalLineToRelative(0.01f)
                close()
                moveTo(5f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _AutoFitHeight24!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFitHeight24: ImageVector? = null
