package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate45Right24: ImageVector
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
                moveTo(21.25f, 10.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(1.19f)
                lineToRelative(-4.22f, -4.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(4.22f, 4.22f)
                horizontalLineToRelative(-1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(-5.32f, -7.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -1f)
                lineToRelative(-9.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.64f, 1.36f)
                lineTo(8.65f, 6.7f)
                lineToRelative(2.64f, 2.64f)
                lineToRelative(-1.22f, 2.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.36f, 0.64f)
                lineToRelative(4.5f, -9.5f)
                close()
                moveToRelative(-3.96f, 4.84f)
                lineTo(10.1f, 6.03f)
                lineToRelative(3.58f, -1.7f)
                lineToRelative(-1.7f, 3.58f)
                close()
                moveTo(15f, 18.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.19f)
                lineTo(3.28f, 9.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(12.44f, 20.5f)
                horizontalLineToRelative(-1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TextDirectionRotate45Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate45Right24: ImageVector? = null
