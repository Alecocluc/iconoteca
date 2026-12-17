package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextDirectionRotate315Right24: ImageVector
    get() {
        if (_TextDirectionRotate315Right24 != null) {
            return _TextDirectionRotate315Right24!!
        }
        _TextDirectionRotate315Right24 = ImageVector.Builder(
            name = "TextDirectionRotate315Right24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.19f)
                lineTo(8.22f, 7.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(4.22f, -4.22f)
                verticalLineToRelative(1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(3.07f, 8.07f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 1f)
                lineToRelative(4.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.36f, -0.64f)
                lineTo(6.7f, 15.35f)
                lineToRelative(2.64f, -2.64f)
                lineToRelative(2.58f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.64f, -1.36f)
                lineToRelative(-9.5f, -4.5f)
                close()
                moveToRelative(4.84f, 3.96f)
                lineTo(6.03f, 13.9f)
                lineToRelative(-1.7f, -3.58f)
                lineToRelative(3.58f, 1.7f)
                close()
                moveTo(18.25f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.19f)
                lineTo(9.22f, 20.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(20.5f, 11.56f)
                verticalLineToRelative(1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _TextDirectionRotate315Right24!!
    }

@Suppress("ObjectPropertyName")
private var _TextDirectionRotate315Right24: ImageVector? = null
