package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DriveFileRename: ImageVector
    get() {
        if (_DriveFileRename != null) {
            return _DriveFileRename!!
        }
        _DriveFileRename = ImageVector.Builder(
            name = "DriveFileRename",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(434f, 700f)
                lineTo(720f, 700f)
                lineTo(720f, 640f)
                lineTo(494f, 640f)
                lineTo(434f, 700f)
                close()
                moveTo(240f, 700f)
                lineTo(363f, 700f)
                lineTo(704f, 358f)
                lineTo(582f, 236f)
                lineTo(240f, 577f)
                lineTo(240f, 700f)
                close()
                moveTo(619f, 358f)
                lineTo(582f, 321f)
                lineTo(619f, 358f)
                close()
                moveTo(300f, 640f)
                lineTo(300f, 602f)
                lineTo(501f, 402f)
                lineTo(520f, 420f)
                lineTo(538f, 439f)
                lineTo(338f, 640f)
                lineTo(300f, 640f)
                close()
                moveTo(520f, 420f)
                lineTo(538f, 439f)
                lineTo(501f, 402f)
                lineTo(520f, 420f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _DriveFileRename!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileRename: ImageVector? = null
