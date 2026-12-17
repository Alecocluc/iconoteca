package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectObjectSkew20: ImageVector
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
                moveTo(15f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(-4f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveTo(3.5f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(6f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(8.11f, 0.75f)
                horizontalLineTo(9.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(4.22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(3.61f, 13f)
                lineTo(5.98f, 6.5f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                lineToRelative(-2.37f, 6.52f)
                curveToRelative(-0.4f, -0.3f, -0.88f, -0.48f, -1.41f, -0.5f)
                close()
                moveToRelative(6.5f, 3.25f)
                horizontalLineTo(5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(4.22f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(2.5f, -3.25f)
                lineToRelative(2.37f, -6.51f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                lineToRelative(-2.37f, 6.52f)
                curveToRelative(-0.4f, -0.3f, -0.88f, -0.48f, -1.41f, -0.5f)
                close()
            }
        }.build()
        return _SelectObjectSkew20!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkew20: ImageVector? = null
