package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextDirectionRotate45Right24: ImageVector
    get() {
        if (_TextDirectionRotate45Right24 != null) {
            return _TextDirectionRotate45Right24!!
        }
        _TextDirectionRotate45Right24 = ImageVector.Builder(
            name = "TextDirectionRotate45Right24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 11.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.09f)
                lineToRelative(-3.04f, -3.05f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, 1.42f)
                lineTo(18.6f, 13f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(-5.6f, -8.07f)
                arcToRelative(1f, 1f, 0f, false, false, -1.33f, -1.33f)
                lineToRelative(-9.5f, 4.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0.86f, 1.8f)
                lineToRelative(2.41f, -1.14f)
                lineToRelative(2.4f, 2.4f)
                lineToRelative(-1.14f, 2.41f)
                arcToRelative(1f, 1f, 0f, true, false, 1.8f, 0.86f)
                lineToRelative(4.5f, -9.5f)
                close()
                moveToRelative(-4.25f, 4.3f)
                lineToRelative(-1.39f, -1.38f)
                lineTo(13.4f, 5.1f)
                lineToRelative(-1.25f, 2.64f)
                close()
                moveTo(15f, 18.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.09f)
                lineToRelative(-9.3f, -9.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(11.58f, 20f)
                horizontalLineToRelative(-0.09f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2.5f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right24: ImageVector? = null
