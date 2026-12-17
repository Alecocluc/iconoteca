package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SelectObjectSkew20: ImageVector
    get() {
        if (_SelectObjectSkew20 != null) {
            return _SelectObjectSkew20!!
        }
        _SelectObjectSkew20 = ImageVector.Builder(
            name = "SelectObjectSkew20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.49f, 6f)
                horizontalLineToRelative(0.01f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.41f, -2f)
                lineToRelative(-0.01f, 0.02f)
                arcTo(1.5f, 1.5f, 0f, false, false, 16.48f, 6f)
                close()
                moveToRelative(-5.4f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.42f, -2f)
                horizontalLineToRelative(-0.01f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                lineToRelative(-0.01f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 0.98f)
                close()
                moveTo(3.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(7.49f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0.02f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.02f, 3f)
                close()
                moveToRelative(-3.62f, 7.03f)
                lineToRelative(2.32f, -6.4f)
                curveToRelative(0.28f, 0.17f, 0.6f, 0.3f, 0.94f, 0.34f)
                lineToRelative(-2.32f, 6.4f)
                curveToRelative(-0.28f, -0.17f, -0.6f, -0.3f, -0.94f, -0.34f)
                close()
                moveTo(14.05f, 5f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(4.1f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(-8.1f, 11f)
                horizontalLineToRelative(4.1f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, 0f, 1f)
                close()
                moveToRelative(6.92f, -2.97f)
                lineToRelative(2.32f, -6.4f)
                curveToRelative(0.28f, 0.17f, 0.6f, 0.3f, 0.94f, 0.34f)
                lineToRelative(-2.32f, 6.4f)
                curveToRelative(-0.28f, -0.17f, -0.6f, -0.3f, -0.94f, -0.34f)
                close()
            }
        }.build()
        return _SelectObjectSkew20!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkew20: ImageVector? = null
