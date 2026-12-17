package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FolderPerson32: ImageVector
    get() {
        if (_FolderPerson32 != null) {
            return _FolderPerson32!!
        }
        _FolderPerson32 = ImageVector.Builder(
            name = "FolderPerson32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 4f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 8.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(8.46f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.07f, -0.44f)
                lineTo(15f, 7.1f)
                lineToRelative(-2.06f, -2.06f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10.46f, 4f)
                horizontalLineTo(6.5f)
                close()
                moveTo(2f, 23.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(8.46f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.48f, -1.03f)
                lineTo(17.4f, 7.5f)
                horizontalLineToRelative(8.09f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 12f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(5f, 5f, 0f, true, false, -8.55f, 4f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -3.92f, 3.94f)
                arcToRelative(5f, 5f, 0f, false, false, 0.11f, 1.06f)
                horizontalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                close()
                moveToRelative(26.5f, -4f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(2.5f, 7.44f)
                curveToRelative(0f, 2.02f, -1.71f, 4.06f, -6f, 4.06f)
                reflectiveCurveToRelative(-6f, -2.03f, -6f, -4.06f)
                arcToRelative(2.43f, 2.43f, 0f, false, true, 2.42f, -2.44f)
                horizontalLineToRelative(7.16f)
                curveToRelative(1.34f, 0f, 2.42f, 1.1f, 2.42f, 2.44f)
                close()
            }
        }.build()
        return _FolderPerson32!!
    }

@Suppress("ObjectPropertyName")
private var _FolderPerson32: ImageVector? = null
